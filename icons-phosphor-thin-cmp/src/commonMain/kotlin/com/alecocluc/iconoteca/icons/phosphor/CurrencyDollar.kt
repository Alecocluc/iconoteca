package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyDollar: ImageVector
    get() {
        if (_CurrencyDollar != null) {
            return _CurrencyDollar!!
        }
        _CurrencyDollar = ImageVector.Builder(
            name = "CurrencyDollar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 124f)
                horizontalLineTo(132f)
                verticalLineTo(52f)
                horizontalLineToRelative(12f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, -44f)
                horizontalLineTo(132f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(112f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, 88f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(72f)
                horizontalLineTo(104f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, 44f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(20f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                close()
                moveToRelative(-40f, 0f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, -72f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(72f)
                close()
                moveToRelative(40f, 80f)
                horizontalLineTo(132f)
                verticalLineTo(132f)
                horizontalLineToRelative(20f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
            }
        }.build()
        return _CurrencyDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollar: ImageVector? = null
