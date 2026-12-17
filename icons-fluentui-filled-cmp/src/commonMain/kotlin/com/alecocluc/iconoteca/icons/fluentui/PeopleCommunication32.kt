package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunication32: ImageVector
    get() {
        if (_PeopleCommunication32 != null) {
            return _PeopleCommunication32!!
        }
        _PeopleCommunication32 = ImageVector.Builder(
            name = "PeopleCommunication32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.7f, 18.7f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 10.6f, 10.6f)
                arcToRelative(1f, 1f, 0f, true, true, -1.41f, -1.41f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -7.78f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, -1.41f, 1.41f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -10.6f)
                close()
                moveToRelative(2.47f, 2.47f)
                arcToRelative(4f, 4f, 0f, false, true, 5.81f, 5.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.49f, -1.34f)
                arcToRelative(2f, 2f, 0f, true, false, -2.98f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, 1.34f)
                arcToRelative(4f, 4f, 0f, false, true, 0.16f, -5.5f)
                close()
                moveTo(16f, 17f)
                arcToRelative(3f, 3f, 0f, false, true, 1.1f, 0.2f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, -2.97f, 8.35f)
                curveToRelative(-0.99f, 0.28f, -2.19f, 0.45f, -3.63f, 0.45f)
                curveTo(2.04f, 26f, 2f, 20.2f, 2f, 20.15f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(23f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _PeopleCommunication32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunication32: ImageVector? = null
