package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CheckFat: ImageVector
    get() {
        if (_CheckFat != null) {
            return _CheckFat!!
        }
        _CheckFat = ImageVector.Builder(
            name = "CheckFat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.15f, 65.46f)
                lineToRelative(-0.07f, -0.07f)
                lineTo(222.15f, 41.85f)
                arcToRelative(20f, 20f, 0f, false, false, -28.22f, -0.06f)
                lineToRelative(-90f, 88.62f)
                lineTo(70f, 97.76f)
                arcToRelative(20f, 20f, 0f, false, false, -28.19f, 0.1f)
                lineToRelative(-24f, 24f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.26f)
                lineToRelative(71.62f, 72f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineTo(246.15f, 93.74f)
                arcTo(20f, 20f, 0f, false, false, 246.15f, 65.46f)
                close()
                moveTo(103.61f, 202.33f)
                lineTo(37.64f, 136f)
                lineTo(56.05f, 117.6f)
                lineTo(90f, 150.24f)
                arcToRelative(20f, 20f, 0f, false, false, 28.12f, 0f)
                lineTo(208f, 61.61f)
                lineToRelative(18.32f, 18f)
                close()
            }
        }.build()
        return _CheckFat!!
    }

@Suppress("ObjectPropertyName")
private var _CheckFat: ImageVector? = null
