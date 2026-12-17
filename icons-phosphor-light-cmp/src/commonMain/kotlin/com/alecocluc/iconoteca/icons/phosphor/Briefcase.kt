package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Briefcase: ImageVector
    get() {
        if (_Briefcase != null) {
            return _Briefcase!!
        }
        _Briefcase = ImageVector.Builder(
            name = "Briefcase",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(106f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(112f)
                arcTo(6f, 6f, 0f, false, true, 106f, 112f)
                close()
                moveTo(230f, 72f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, true, 40f, 58f)
                horizontalLineTo(82f)
                verticalLineTo(48f)
                arcToRelative(22f, 22f, 0f, false, true, 22f, -22f)
                horizontalLineToRelative(48f)
                arcToRelative(22f, 22f, 0f, false, true, 22f, 22f)
                verticalLineTo(58f)
                horizontalLineToRelative(42f)
                arcTo(14f, 14f, 0f, false, true, 230f, 72f)
                close()
                moveTo(94f, 58f)
                horizontalLineToRelative(68f)
                verticalLineTo(48f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(104f)
                arcTo(10f, 10f, 0f, false, false, 94f, 48f)
                close()
                moveTo(38f, 72f)
                verticalLineToRelative(42.79f)
                arcTo(186f, 186f, 0f, false, false, 128f, 138f)
                arcToRelative(185.91f, 185.91f, 0f, false, false, 90f, -23.22f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, false, 38f, 72f)
                close()
                moveTo(218f, 200f)
                verticalLineTo(128.37f)
                arcTo(198.12f, 198.12f, 0f, false, true, 128f, 150f)
                arcToRelative(198.05f, 198.05f, 0f, false, true, -90f, -21.62f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcTo(2f, 2f, 0f, false, false, 218f, 200f)
                close()
            }
        }.build()
        return _Briefcase!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase: ImageVector? = null
