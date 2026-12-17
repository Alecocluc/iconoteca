package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ClosedCaptionDisabled: ImageVector
    get() {
        if (_ClosedCaptionDisabled != null) {
            return _ClosedCaptionDisabled!!
        }
        _ClosedCaptionDisabled = ImageVector.Builder(
            name = "ClosedCaptionDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(21f)
                verticalLineToRelative(14.17f)
                lineTo(17.83f, 15f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(-1.83f, -1.83f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(18f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(1.17f)
                lineTo(6.83f, 4f)
                close()
                moveToRelative(12.95f, 18.61f)
                lineTo(17.17f, 20f)
                horizontalLineTo(3f)
                verticalLineTo(5.83f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveTo(11f, 13.83f)
                lineToRelative(-0.83f, -0.83f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(0.17f)
                lineTo(6.17f, 9f)
                horizontalLineTo(6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-1.17f)
                close()
            }
        }.build()
        return _ClosedCaptionDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionDisabled: ImageVector? = null
