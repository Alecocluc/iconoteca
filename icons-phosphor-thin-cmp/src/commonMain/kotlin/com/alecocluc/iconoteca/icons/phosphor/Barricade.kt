package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Barricade: ImageVector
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
                moveTo(224f, 68f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 80f)
                verticalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(60f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(188f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(164f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 224f, 68f)
                close()
                moveToRelative(4f, 12f)
                verticalLineToRelative(58.34f)
                lineTo(165.66f, 76f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 80f)
                close()
                moveTo(32f, 76f)
                horizontalLineTo(82.34f)
                lineToRelative(80f, 80f)
                horizontalLineTo(101.66f)
                lineTo(28f, 82.34f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, true, 32f, 76f)
                close()
                moveToRelative(-4f, 76f)
                verticalLineTo(93.66f)
                lineTo(90.34f, 156f)
                horizontalLineTo(32f)
                arcTo(4f, 4f, 0f, false, true, 28f, 152f)
                close()
                moveToRelative(196f, 4f)
                horizontalLineTo(173.66f)
                lineToRelative(-80f, -80f)
                horizontalLineToRelative(60.68f)
                lineTo(228f, 149.66f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, true, 224f, 156f)
                close()
            }
        }.build()
        return _Barricade!!
    }

@Suppress("ObjectPropertyName")
private var _Barricade: ImageVector? = null
