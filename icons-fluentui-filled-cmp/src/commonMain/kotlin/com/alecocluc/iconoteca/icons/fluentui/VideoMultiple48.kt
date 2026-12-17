package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoMultiple48: ImageVector
    get() {
        if (_VideoMultiple48 != null) {
            return _VideoMultiple48!!
        }
        _VideoMultiple48 = ImageVector.Builder(
            name = "VideoMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 9f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6.25f, 6.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 3.45f, 2.8f, 6.25f, 6.25f, 6.25f)
                horizontalLineToRelative(12f)
                curveTo(30.2f, 34f, 33f, 31.2f, 33f, 27.75f)
                verticalLineToRelative(-12.5f)
                curveTo(33f, 11.8f, 30.2f, 9f, 26.75f, 9f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(6.5f, 15.25f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, 0.02f, -0.51f)
                arcTo(6.24f, 6.24f, 0f, false, false, 4f, 19.75f)
                verticalLineToRelative(8f)
                curveTo(4f, 33.69f, 8.81f, 38.5f, 14.75f, 38.5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(2.05f, 0f, 3.87f, -0.99f, 5.01f, -2.52f)
                lineToRelative(-0.51f, 0.02f)
                horizontalLineToRelative(-12f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, -8.25f, -8.25f)
                verticalLineToRelative(-12.5f)
                close()
                moveToRelative(37.5f, -1f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.08f, -2.68f)
                lineTo(35f, 14.24f)
                verticalLineToRelative(14.52f)
                lineToRelative(3.92f, 2.67f)
                arcTo(3.25f, 3.25f, 0f, false, false, 44f, 28.75f)
                verticalLineToRelative(-14.5f)
                close()
            }
        }.build()
        return _VideoMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple48: ImageVector? = null
