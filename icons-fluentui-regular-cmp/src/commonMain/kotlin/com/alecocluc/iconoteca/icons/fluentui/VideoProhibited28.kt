package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoProhibited28: ImageVector
    get() {
        if (_VideoProhibited28 != null) {
            return _VideoProhibited28!!
        }
        _VideoProhibited28 = ImageVector.Builder(
            name = "VideoProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, 13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 0f, -13f)
                close()
                moveTo(4.53f, 23.53f)
                arcToRelative(5f, 5f, 0f, false, false, 7f, -7f)
                lineToRelative(-7f, 7f)
                close()
                moveTo(7.5f, 14.5f)
                arcToRelative(5f, 5f, 0f, false, false, -4.03f, 7.97f)
                lineToRelative(7f, -7f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -2.97f, -0.97f)
                close()
                moveTo(15.25f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, true, 19f, 9.75f)
                verticalLineToRelative(0.5f)
                lineToRelative(4.25f, -2.94f)
                curveToRelative(1.16f, -0.8f, 2.75f, 0.03f, 2.75f, 1.44f)
                verticalLineToRelative(10.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.75f, 1.43f)
                lineTo(19f, 17.75f)
                verticalLineToRelative(0.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.25f, 22f)
                horizontalLineToRelative(-0.68f)
                curveToRelative(0.17f, -0.48f, 0.3f, -0.98f, 0.36f, -1.5f)
                horizontalLineToRelative(0.32f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineToRelative(3.4f)
                curveToRelative(-0.55f, 0.36f, -1.06f, 0.78f, -1.5f, 1.25f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5.75f, 6f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(9.25f, 2.75f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                lineTo(19f, 12.07f)
                verticalLineToRelative(3.85f)
                lineToRelative(5.1f, 3.53f)
                curveToRelative(0.17f, 0.11f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineTo(8.74f)
                close()
            }
        }.build()
        return _VideoProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited28: ImageVector? = null
