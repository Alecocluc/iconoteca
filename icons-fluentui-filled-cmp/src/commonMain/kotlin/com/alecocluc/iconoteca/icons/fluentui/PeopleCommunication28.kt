package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunication28: ImageVector
    get() {
        if (_PeopleCommunication28 != null) {
            return _PeopleCommunication28!!
        }
        _PeopleCommunication28 = ImageVector.Builder(
            name = "PeopleCommunication28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.4f, 15.9f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 9.2f, 9.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                arcToRelative(5f, 5f, 0f, true, false, -7.08f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -9.2f)
                close()
                moveToRelative(1.77f, 1.77f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -3.54f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                close()
                moveToRelative(-2.28f, -2.66f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -2.1f, 7.56f)
                curveToRelative(-0.9f, 0.27f, -1.98f, 0.43f, -3.29f, 0.43f)
                curveTo(2f, 23f, 2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.64f)
                close()
                moveTo(9.5f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(20f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
            }
        }.build()
        return _PeopleCommunication28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunication28: ImageVector? = null
