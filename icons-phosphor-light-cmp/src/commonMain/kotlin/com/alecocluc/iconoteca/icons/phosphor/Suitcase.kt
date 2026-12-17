package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Suitcase: ImageVector
    get() {
        if (_Suitcase != null) {
            return _Suitcase!!
        }
        _Suitcase = ImageVector.Builder(
            name = "Suitcase",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 58f)
                horizontalLineTo(174f)
                verticalLineTo(48f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(104f)
                arcTo(22f, 22f, 0f, false, false, 82f, 48f)
                verticalLineTo(58f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 72f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 216f, 58f)
                close()
                moveTo(94f, 48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(48f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(58f)
                horizontalLineTo(94f)
                close()
                moveToRelative(68f, 22f)
                verticalLineTo(202f)
                horizontalLineTo(94f)
                verticalLineTo(70f)
                close()
                moveTo(38f, 200f)
                verticalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(82f)
                verticalLineTo(202f)
                horizontalLineTo(40f)
                arcTo(2f, 2f, 0f, false, true, 38f, 200f)
                close()
                moveToRelative(180f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(174f)
                verticalLineTo(70f)
                horizontalLineToRelative(42f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Suitcase!!
    }

@Suppress("ObjectPropertyName")
private var _Suitcase: ImageVector? = null
