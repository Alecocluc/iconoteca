package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarLineHorizontal320: ImageVector
    get() {
        if (_StarLineHorizontal320 != null) {
            return _StarLineHorizontal320!!
        }
        _StarLineHorizontal320 = ImageVector.Builder(
            name = "StarLineHorizontal320",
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
                lineTo(12.92f, 7f)
                horizontalLineToRelative(4.58f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4.58f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -0.56f)
                lineTo(10f, 3.34f)
                lineTo(8.07f, 7.25f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, 0.55f)
                lineTo(3f, 8.43f)
                lineToRelative(3.12f, 3.04f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, 0.89f)
                lineToRelative(-0.75f, 4.3f)
                lineToRelative(4.1f, -2.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, 0.89f)
                lineToRelative(-4.09f, 2.15f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, -1.05f)
                lineToRelative(0.74f, -4.3f)
                lineTo(2.3f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.9f)
                close()
                moveToRelative(2.9f, 7.6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _StarLineHorizontal320!!
    }

@Suppress("ObjectPropertyName")
private var _StarLineHorizontal320: ImageVector? = null
