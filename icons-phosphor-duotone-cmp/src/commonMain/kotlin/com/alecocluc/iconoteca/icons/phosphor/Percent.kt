package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Percent: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(95.8f, 56.2f)
                arcToRelative(28f, 28f, 0f, true, true, -39.6f, 0f)
                arcTo(28f, 28f, 0f, false, true, 95.8f, 56.2f)
                close()
                moveToRelative(104f, 104f)
                arcToRelative(28f, 28f, 0f, true, false, 0f, 39.6f)
                arcTo(28f, 28f, 0f, false, false, 199.8f, 160.2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.66f, 61.64f)
                lineToRelative(-144f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(144f, -144f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.31f)
                close()
                moveTo(50.54f, 101.44f)
                arcToRelative(36f, 36f, 0f, false, true, 50.92f, -50.91f)
                horizontalLineToRelative(0f)
                arcToRelative(36f, 36f, 0f, false, true, -50.92f, 50.91f)
                close()
                moveTo(56f, 76f)
                arcTo(20f, 20f, 0f, true, false, 90.14f, 61.84f)
                horizontalLineToRelative(0f)
                arcTo(20f, 20f, 0f, false, false, 56f, 76f)
                close()
                moveTo(216f, 180f)
                arcToRelative(36f, 36f, 0f, true, true, -10.54f, -25.46f)
                horizontalLineToRelative(0f)
                arcTo(35.76f, 35.76f, 0f, false, true, 216f, 180f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(20f, 20f, 0f, true, false, -5.86f, 14.14f)
                arcTo(19.87f, 19.87f, 0f, false, false, 200f, 180f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
