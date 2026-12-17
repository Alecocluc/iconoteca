package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Barricade: ImageVector
    get() {
        if (_Barricade != null) {
            return _Barricade!!
        }
        _Barricade = ImageVector.Builder(
            name = "Barricade",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 66f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(58f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(166f)
                horizontalLineTo(186f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(166f)
                horizontalLineToRelative(26f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 224f, 66f)
                close()
                moveToRelative(2f, 14f)
                verticalLineToRelative(53.52f)
                lineTo(170.48f, 78f)
                horizontalLineTo(224f)
                arcTo(2f, 2f, 0f, false, true, 226f, 80f)
                close()
                moveTo(32f, 78f)
                horizontalLineTo(81.52f)
                lineToRelative(76f, 76f)
                horizontalLineToRelative(-55f)
                lineTo(30f, 81.52f)
                verticalLineTo(80f)
                arcTo(2f, 2f, 0f, false, true, 32f, 78f)
                close()
                moveToRelative(-2f, 74f)
                verticalLineTo(98.48f)
                lineTo(85.52f, 154f)
                horizontalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 30f, 152f)
                close()
                moveToRelative(194f, 2f)
                horizontalLineTo(174.48f)
                lineToRelative(-76f, -76f)
                horizontalLineToRelative(55f)
                lineTo(226f, 150.48f)
                verticalLineTo(152f)
                arcTo(2f, 2f, 0f, false, true, 224f, 154f)
                close()
            }
        }.build()
        return _Barricade!!
    }

@Suppress("ObjectPropertyName")
private var _Barricade: ImageVector? = null
