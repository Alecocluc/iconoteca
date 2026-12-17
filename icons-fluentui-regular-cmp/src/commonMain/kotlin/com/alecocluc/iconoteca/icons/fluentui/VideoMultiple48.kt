package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoMultiple48: ImageVector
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
                moveTo(8.5f, 15.25f)
                curveTo(8.5f, 11.8f, 11.3f, 9f, 14.75f, 9f)
                horizontalLineToRelative(12.5f)
                curveToRelative(3.45f, 0f, 6.25f, 2.8f, 6.25f, 6.25f)
                verticalLineToRelative(0.01f)
                lineToRelative(5.42f, -3.69f)
                arcTo(3.25f, 3.25f, 0f, false, true, 44f, 14.26f)
                verticalLineToRelative(14.49f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -5.08f, 2.68f)
                lineToRelative(-5.42f, -3.7f)
                verticalLineToRelative(0.02f)
                curveToRelative(0f, 3.45f, -2.8f, 6.25f, -6.25f, 6.25f)
                horizontalLineToRelative(-12.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -6.25f, -6.25f)
                verticalLineToRelative(-12.5f)
                close()
                moveToRelative(25f, 9.46f)
                lineToRelative(6.82f, 4.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.18f, -0.62f)
                verticalLineToRelative(-14.5f)
                curveToRelative(0f, -0.6f, -0.68f, -0.95f, -1.18f, -0.61f)
                lineToRelative(-6.82f, 4.65f)
                verticalLineToRelative(6.42f)
                close()
                moveTo(14.75f, 11.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 11f, 15.25f)
                verticalLineToRelative(12.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 31f, 27.75f)
                verticalLineToRelative(-12.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-12.5f)
                close()
                moveTo(6.5f, 15.25f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, 0.02f, -0.51f)
                arcTo(6.24f, 6.24f, 0f, false, false, 4f, 19.75f)
                verticalLineToRelative(8f)
                curveTo(4f, 33.69f, 8.81f, 38.5f, 14.75f, 38.5f)
                horizontalLineToRelative(8f)
                curveToRelative(2.05f, 0f, 3.87f, -0.99f, 5.01f, -2.52f)
                lineToRelative(-0.51f, 0.02f)
                horizontalLineToRelative(-12.5f)
                arcToRelative(8.25f, 8.25f, 0f, false, true, -8.25f, -8.25f)
                verticalLineToRelative(-12.5f)
                close()
            }
        }.build()
        return _VideoMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple48: ImageVector? = null
