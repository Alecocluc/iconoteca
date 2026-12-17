package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunication20: ImageVector
    get() {
        if (_PeopleCommunication20 != null) {
            return _PeopleCommunication20!!
        }
        _PeopleCommunication20 = ImageVector.Builder(
            name = "PeopleCommunication20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.32f, 11.32f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 6.36f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -4.96f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.36f)
                close()
                moveToRelative(1.41f, 1.41f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 3.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.12f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.53f)
                close()
                moveTo(10f, 10f)
                curveToRelative(0.36f, 0f, 0.7f, 0.1f, 1f, 0.26f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, -1.88f, 5.4f)
                curveToRelative(-0.64f, 0.2f, -1.42f, 0.34f, -2.37f, 0.34f)
                curveToRelative(-5.25f, 0f, -5.25f, -4f, -5.25f, -4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                close()
                moveTo(6.75f, 2.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -6.5f)
                close()
                moveTo(14.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _PeopleCommunication20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunication20: ImageVector? = null
