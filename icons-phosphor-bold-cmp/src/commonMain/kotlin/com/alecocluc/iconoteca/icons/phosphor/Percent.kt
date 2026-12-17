package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Percent: ImageVector
    get() {
        if (_Percent != null) {
            return _Percent!!
        }
        _Percent = ImageVector.Builder(
            name = "Percent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.49f, 64.47f)
                lineToRelative(-144f, 144f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(144f, -144f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
                moveTo(47.72f, 104.27f)
                arcTo(40f, 40f, 0f, true, true, 76f, 116f)
                arcTo(39.72f, 39.72f, 0f, false, true, 47.72f, 104.27f)
                close()
                moveTo(60f, 76f)
                arcToRelative(16f, 16f, 0f, true, false, 4.69f, -11.31f)
                arcTo(15.87f, 15.87f, 0f, false, false, 60f, 76f)
                close()
                moveTo(220f, 180f)
                arcToRelative(40f, 40f, 0f, true, true, -11.72f, -28.29f)
                arcTo(39.71f, 39.71f, 0f, false, true, 220f, 180f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(15.87f, 15.87f, 0f, false, false, -4.69f, -11.32f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, true, false, 196f, 180f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
