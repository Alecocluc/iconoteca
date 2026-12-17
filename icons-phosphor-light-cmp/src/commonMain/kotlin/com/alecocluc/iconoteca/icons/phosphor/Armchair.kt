package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Armchair: ImageVector
    get() {
        if (_Armchair != null) {
            return _Armchair!!
        }
        _Armchair = ImageVector.Builder(
            name = "Armchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 90.48f)
                verticalLineTo(72f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, -38f)
                horizontalLineTo(80f)
                arcTo(38f, 38f, 0f, false, false, 42f, 72f)
                verticalLineTo(90.48f)
                arcToRelative(38f, 38f, 0f, false, false, 0f, 75.05f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(165.53f)
                arcToRelative(38f, 38f, 0f, false, false, 0f, -75f)
                close()
                moveTo(80f, 46f)
                horizontalLineToRelative(96f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                verticalLineTo(90.48f)
                arcTo(38.05f, 38.05f, 0f, false, false, 170f, 128f)
                verticalLineToRelative(2f)
                horizontalLineTo(86f)
                verticalLineToRelative(-2f)
                arcTo(38.05f, 38.05f, 0f, false, false, 54f, 90.48f)
                verticalLineTo(72f)
                arcTo(26f, 26f, 0f, false, true, 80f, 46f)
                close()
                moveTo(208.35f, 154f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(160f)
                horizontalLineToRelative(0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineToRelative(-0.35f)
                arcTo(26f, 26f, 0f, true, true, 74f, 128f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(142f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(128f)
                arcToRelative(26f, 26f, 0f, true, true, 26.35f, 26f)
                close()
            }
        }.build()
        return _Armchair!!
    }

@Suppress("ObjectPropertyName")
private var _Armchair: ImageVector? = null
