package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunication24: ImageVector
    get() {
        if (_PeopleCommunication24 != null) {
            return _PeopleCommunication24!!
        }
        _PeopleCommunication24 = ImageVector.Builder(
            name = "PeopleCommunication24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.11f, 13.61f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.78f, 7.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -7.78f)
                close()
                moveTo(11.75f, 13f)
                curveToRelative(0.17f, 0f, 0.34f, 0.02f, 0.5f, 0.06f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -1.41f, 6.5f)
                arcTo(8.4f, 8.4f, 0f, false, true, 8f, 20f)
                curveToRelative(-6f, 0f, -6f, -4.5f, -6f, -4.5f)
                verticalLineToRelative(-0.25f)
                curveTo(2f, 14.01f, 3f, 13f, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(3.14f, 2.38f)
                arcToRelative(3f, 3f, 0f, false, true, 4.24f, 4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.12f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -4.24f)
                close()
                moveTo(8f, 3f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(9f, 2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _PeopleCommunication24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunication24: ImageVector? = null
