package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RepeatOn: ImageVector
    get() {
        if (_RepeatOn != null) {
            return _RepeatOn!!
        }
        _RepeatOn = ImageVector.Builder(
            name = "RepeatOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 1f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2f, 18f)
                horizontalLineTo(6.83f)
                lineToRelative(1.58f, 1.58f)
                lineTo(7f, 22f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
                lineToRelative(1.41f, 1.42f)
                lineTo(6.83f, 17f)
                horizontalLineTo(17f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(-2f, -9f)
                lineToRelative(-1.41f, -1.42f)
                lineTo(17.17f, 7f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(12.17f)
                lineToRelative(-1.58f, -1.58f)
                lineTo(17f, 2f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
                close()
            }
        }.build()
        return _RepeatOn!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOn: ImageVector? = null
