package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CreditCardPerson20: ImageVector
    get() {
        if (_CreditCardPerson20 != null) {
            return _CreditCardPerson20!!
        }
        _CreditCardPerson20 = ImageVector.Builder(
            name = "CreditCardPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineTo(8f)
                horizontalLineTo(2f)
                verticalLineTo(6.75f)
                close()
                moveTo(2f, 9f)
                horizontalLineToRelative(12.5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.23f, 5.01f)
                curveToRelative(-1.1f, 0.1f, -2f, 0.92f, -2.22f, 1.99f)
                horizontalLineToRelative(-5.3f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineTo(9f)
                close()
                moveToRelative(14.5f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(11f, 17.75f, 11f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _CreditCardPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardPerson20: ImageVector? = null
