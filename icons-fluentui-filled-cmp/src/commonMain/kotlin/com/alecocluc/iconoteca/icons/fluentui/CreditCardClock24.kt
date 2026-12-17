package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CreditCardClock24: ImageVector
    get() {
        if (_CreditCardClock24 != null) {
            return _CreditCardClock24!!
        }
        _CreditCardClock24 = ImageVector.Builder(
            name = "CreditCardClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(20f)
                verticalLineTo(8.25f)
                curveTo(22f, 6.45f, 20.54f, 5f, 18.75f, 5f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineToRelative(5.92f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 6.33f, -8f)
                horizontalLineTo(2f)
                verticalLineToRelative(4.75f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _CreditCardClock24!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardClock24: ImageVector? = null
