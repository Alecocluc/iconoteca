package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarArrowBack20: ImageVector
    get() {
        if (_StarArrowBack20 != null) {
            return _StarArrowBack20!!
        }
        _StarArrowBack20 = ImageVector.Builder(
            name = "StarArrowBack20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.1f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(1.93f, 3.91f)
                lineToRelative(4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-0.55f, 0.54f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.96f, 6.26f)
                lineToRelative(-3.05f, 1.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, -1.05f)
                lineToRelative(0.74f, -4.3f)
                lineTo(2.3f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.9f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.9f, -6.4f)
                lineToRelative(-0.9f, 0.9f)
                horizontalLineToRelative(1.55f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17f, 16.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(0.9f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.7f)
                lineToRelative(-1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.76f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _StarArrowBack20!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowBack20: ImageVector? = null
