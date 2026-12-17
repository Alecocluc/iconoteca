package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TennisBall: ImageVector
    get() {
        if (_TennisBall != null) {
            return _TennisBall!!
        }
        _TennisBall = ImageVector.Builder(
            name = "TennisBall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.74f, 57.29f)
                arcTo(99.39f, 99.39f, 0f, false, false, 128f, 28f)
                horizontalLineToRelative(-0.19f)
                arcToRelative(100f, 100f, 0f, true, false, 70.93f, 29.29f)
                close()
                moveTo(62.92f, 63f)
                arcToRelative(91.38f, 91.38f, 0f, false, true, 60.8f, -26.85f)
                arcTo(91.31f, 91.31f, 0f, false, true, 96.87f, 96.89f)
                arcTo(91.44f, 91.44f, 0f, false, true, 36.1f, 123.73f)
                arcTo(91.61f, 91.61f, 0f, false, true, 62.92f, 63f)
                close()
                moveTo(36.09f, 131.74f)
                arcToRelative(99.36f, 99.36f, 0f, false, false, 66.44f, -29.2f)
                arcToRelative(99.25f, 99.25f, 0f, false, false, 29.21f, -66.45f)
                arcToRelative(91.9f, 91.9f, 0f, false, true, 88.17f, 88.17f)
                arcToRelative(100f, 100f, 0f, false, false, -95.65f, 95.65f)
                arcToRelative(91.9f, 91.9f, 0f, false, true, -88.17f, -88.17f)
                close()
                moveToRelative(157f, 61.31f)
                arcToRelative(91.38f, 91.38f, 0f, false, true, -60.8f, 26.85f)
                arcToRelative(92f, 92f, 0f, false, true, 87.62f, -87.63f)
                arcTo(91.61f, 91.61f, 0f, false, true, 193.08f, 193.05f)
                close()
            }
        }.build()
        return _TennisBall!!
    }

@Suppress("ObjectPropertyName")
private var _TennisBall: ImageVector? = null
