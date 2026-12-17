package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeQuick24: ImageVector
    get() {
        if (_CubeQuick24 != null) {
            return _CubeQuick24!!
        }
        _CubeQuick24 = ImageVector.Builder(
            name = "CubeQuick24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.6f, 6.22f)
                arcToRelative(2f, 2f, 0f, false, true, 1.8f, 0f)
                lineToRelative(3.5f, 1.76f)
                arcTo(2f, 2f, 0f, false, true, 22f, 9.77f)
                verticalLineToRelative(4.46f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, 1.79f)
                lineToRelative(-3.5f, 1.77f)
                arcToRelative(2f, 2f, 0f, false, true, -1.8f, 0f)
                lineToRelative(-3.5f, -1.77f)
                arcToRelative(2f, 2f, 0f, false, true, -1.1f, -1.79f)
                verticalLineTo(9.77f)
                arcToRelative(2f, 2f, 0f, false, true, 1.1f, -1.79f)
                lineToRelative(3.5f, -1.76f)
                close()
                moveToRelative(-2.02f, 4.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.33f, 1f)
                lineToRelative(1.84f, 0.94f)
                verticalLineToRelative(1.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-1.9f)
                lineToRelative(1.84f, -0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.68f, -1.33f)
                lineToRelative(-1.91f, 0.97f)
                lineToRelative(-1.91f, -0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0.33f)
                close()
                moveTo(4.75f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveToRelative(-2f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(4f, 15.75f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _CubeQuick24!!
    }

@Suppress("ObjectPropertyName")
private var _CubeQuick24: ImageVector? = null
