package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Backpack: ImageVector
    get() {
        if (_Backpack != null) {
            return _Backpack!!
        }
        _Backpack = ImageVector.Builder(
            name = "Backpack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(166f, 42.34f)
                verticalLineTo(32f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(112f)
                arcTo(22f, 22f, 0f, false, false, 90f, 32f)
                verticalLineTo(42.34f)
                arcTo(54.07f, 54.07f, 0f, false, false, 42f, 96f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(96f)
                arcTo(54.07f, 54.07f, 0f, false, false, 166f, 42.34f)
                close()
                moveTo(112f, 22f)
                horizontalLineToRelative(32f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(42f)
                horizontalLineTo(102f)
                verticalLineTo(32f)
                arcTo(10f, 10f, 0f, false, true, 112f, 22f)
                close()
                moveToRelative(58f, 140f)
                horizontalLineTo(86f)
                verticalLineTo(152f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, -10f)
                horizontalLineToRelative(64f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(86f, 174f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(174f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(44f)
                horizontalLineTo(86f)
                close()
                moveToRelative(116f, 42f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(182f)
                verticalLineTo(152f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(96f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(66f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(96f)
                arcTo(42f, 42f, 0f, false, true, 96f, 54f)
                horizontalLineToRelative(64f)
                arcToRelative(42f, 42f, 0f, false, true, 42f, 42f)
                close()
                moveTo(150f, 88f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 150f, 88f)
                close()
            }
        }.build()
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null
