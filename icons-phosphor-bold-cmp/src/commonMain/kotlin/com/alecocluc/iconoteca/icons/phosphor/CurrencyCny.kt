package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyCny: ImageVector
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
                moveTo(52f, 64f)
                arcTo(12f, 12f, 0f, false, true, 64f, 52f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 52f, 64f)
                close()
                moveTo(216f, 164f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(132f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(92f)
                verticalLineToRelative(4f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, 76f, -76f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(44f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(176f)
                arcTo(12f, 12f, 0f, false, false, 216f, 164f)
                close()
            }
        }.build()
        return _CurrencyCny!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyCny: ImageVector? = null
