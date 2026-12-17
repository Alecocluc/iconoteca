package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.RainbowCloud: ImageVector
    get() {
        if (_RainbowCloud != null) {
            return _RainbowCloud!!
        }
        _RainbowCloud = ImageVector.Builder(
            name = "RainbowCloud",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 160f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                horizontalLineTo(152f)
                curveToRelative(-17.65f, 0f, -32f, -14.75f, -32f, -32.89f)
                reflectiveCurveToRelative(14.35f, -32.89f, 32f, -32.89f)
                arcToRelative(31f, 31f, 0f, false, true, 3.34f, 0.18f)
                arcTo(48f, 48f, 0f, false, true, 248f, 160f)
                close()
                moveTo(112f, 72f)
                arcToRelative(87.57f, 87.57f, 0f, false, true, 61.35f, 24.91f)
                arcTo(8f, 8f, 0f, false, false, 184.5f, 85.44f)
                arcTo(104f, 104f, 0f, false, false, 8f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                arcTo(88.1f, 88.1f, 0f, false, true, 112f, 72f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(55.58f, 55.58f, 0f, false, true, 33.13f, 10.84f)
                arcTo(8f, 8f, 0f, true, false, 154.6f, 102f)
                arcTo(72f, 72f, 0f, false, false, 40f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                arcTo(56.06f, 56.06f, 0f, false, true, 112f, 104f)
                close()
                moveToRelative(15.21f, 26.71f)
                arcToRelative(8f, 8f, 0f, false, false, -5.94f, -9.63f)
                arcTo(40f, 40f, 0f, false, false, 72f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                arcToRelative(24f, 24f, 0f, false, true, 29.57f, -23.35f)
                arcTo(8f, 8f, 0f, false, false, 127.21f, 130.71f)
                close()
            }
        }.build()
        return _RainbowCloud!!
    }

@Suppress("ObjectPropertyName")
private var _RainbowCloud: ImageVector? = null
