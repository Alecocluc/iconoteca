package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarThreeQuarter20: ImageVector
    get() {
        if (_StarThreeQuarter20 != null) {
            return _StarThreeQuarter20!!
        }
        _StarThreeQuarter20 = ImageVector.Builder(
            name = "StarThreeQuarter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.9f, 2.9f)
                lineToRelative(1.93f, 3.91f)
                lineToRelative(4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-3.12f, 3.05f)
                lineToRelative(0.73f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 1.05f)
                lineTo(10f, 15.51f)
                lineToRelative(-3.86f, 2.03f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, -1.05f)
                lineToRelative(0.74f, -4.3f)
                lineTo(2.3f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                close()
                moveTo(12f, 7.37f)
                verticalLineToRelative(8.06f)
                lineToRelative(2.33f, 1.23f)
                lineToRelative(-0.74f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.29f, -0.89f)
                lineTo(17f, 8.43f)
                lineToRelative(-4.32f, -0.63f)
                arcToRelative(1f, 1f, 0f, false, true, -0.68f, -0.43f)
                close()
            }
        }.build()
        return _StarThreeQuarter20!!
    }

@Suppress("ObjectPropertyName")
private var _StarThreeQuarter20: ImageVector? = null
