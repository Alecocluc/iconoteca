package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CreditCardClock28: ImageVector
    get() {
        if (_CreditCardClock28 != null) {
            return _CreditCardClock28!!
        }
        _CreditCardClock28 = ImageVector.Builder(
            name = "CreditCardClock28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 8.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-0.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 5f)
                horizontalLineTo(5.75f)
                close()
                moveTo(2f, 19.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(4.4f)
                arcTo(7.5f, 7.5f, 0f, false, false, 13.43f, 23f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 19.25f)
                close()
                moveToRelative(25f, 1.25f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-6.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(21f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CreditCardClock28!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardClock28: ImageVector? = null
