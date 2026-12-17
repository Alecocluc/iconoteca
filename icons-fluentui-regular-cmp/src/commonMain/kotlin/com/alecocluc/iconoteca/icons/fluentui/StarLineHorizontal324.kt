package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarLineHorizontal324: ImageVector
    get() {
        if (_StarLineHorizontal324 != null) {
            return _StarLineHorizontal324!!
        }
        _StarLineHorizontal324 = ImageVector.Builder(
            name = "StarLineHorizontal324",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.2f, 3.1f)
                curveToRelative(-0.49f, -1f, -1.92f, -1f, -2.41f, 0f)
                lineTo(8.43f, 7.88f)
                lineToRelative(-5.27f, 0.77f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, -0.75f, 2.3f)
                lineToRelative(3.81f, 3.72f)
                lineToRelative(-0.9f, 5.25f)
                arcToRelative(1.35f, 1.35f, 0f, false, false, 1.96f, 1.42f)
                lineToRelative(5.07f, -2.66f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.7f, -1.33f)
                lineToRelative(-4.8f, 2.52f)
                lineToRelative(0.87f, -5.03f)
                curveToRelative(0.07f, -0.43f, -0.07f, -0.88f, -0.4f, -1.2f)
                lineTo(3.68f, 10.1f)
                lineToRelative(5.05f, -0.74f)
                curveToRelative(0.44f, -0.06f, 0.82f, -0.34f, 1.02f, -0.74f)
                lineTo(12f, 4.04f)
                lineToRelative(2.49f, 5.04f)
                curveToRelative(0.12f, 0.26f, 0.38f, 0.42f, 0.67f, 0.42f)
                horizontalLineToRelative(6.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.62f)
                lineTo(13.2f, 3.1f)
                close()
                moveToRelative(1.3f, 9.65f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0f, 4f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _StarLineHorizontal324!!
    }

@Suppress("ObjectPropertyName")
private var _StarLineHorizontal324: ImageVector? = null
