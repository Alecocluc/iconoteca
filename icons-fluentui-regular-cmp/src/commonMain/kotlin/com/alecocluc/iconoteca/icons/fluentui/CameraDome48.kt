package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraDome48: ImageVector
    get() {
        if (_CameraDome48 != null) {
            return _CameraDome48!!
        }
        _CameraDome48 = ImageVector.Builder(
            name = "CameraDome48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7.25f)
                curveTo(4f, 5.45f, 5.46f, 4f, 7.25f, 4f)
                horizontalLineToRelative(33.5f)
                curveTo(42.55f, 4f, 44f, 5.46f, 44f, 7.25f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 1.35f, -0.83f, 2.51f, -2f, 3f)
                verticalLineTo(26f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                verticalLineTo(12.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2f, -3f)
                verticalLineToRelative(-2.5f)
                close()
                moveTo(8.5f, 13f)
                verticalLineToRelative(13f)
                arcToRelative(15.5f, 15.5f, 0f, false, false, 31f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(-31f)
                close()
                moveToRelative(33f, -3.25f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(33.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveTo(15.5f, 27f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
                moveTo(24f, 16f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, 22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, -22f)
                close()
                moveToRelative(-6f, 11f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _CameraDome48!!
    }

@Suppress("ObjectPropertyName")
private var _CameraDome48: ImageVector? = null
