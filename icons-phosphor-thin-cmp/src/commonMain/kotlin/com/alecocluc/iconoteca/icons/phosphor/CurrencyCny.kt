package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyCny: ImageVector
    get() {
        if (_CurrencyCny != null) {
            return _CurrencyCny!!
        }
        _CurrencyCny = ImageVector.Builder(
            name = "CurrencyCny",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(64f)
                arcTo(4f, 4f, 0f, false, true, 60f, 64f)
                close()
                moveTo(216f, 172f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(124f)
                horizontalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(12f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, 60f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                verticalLineTo(124f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(52f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(176f)
                arcTo(4f, 4f, 0f, false, false, 216f, 172f)
                close()
            }
        }.build()
        return _CurrencyCny!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCny: ImageVector? = null
