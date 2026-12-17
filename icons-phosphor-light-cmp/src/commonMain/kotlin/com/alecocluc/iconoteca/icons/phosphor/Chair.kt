package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Chair: ImageVector
    get() {
        if (_Chair != null) {
            return _Chair!!
        }
        _Chair = ImageVector.Builder(
            name = "Chair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 138f)
                horizontalLineTo(174f)
                verticalLineTo(102f)
                horizontalLineToRelative(18f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 40f)
                verticalLineTo(88f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(82f)
                verticalLineToRelative(36f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(16f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(58f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(182f)
                horizontalLineTo(186f)
                verticalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(182f)
                horizontalLineToRelative(10f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(152f)
                arcTo(14f, 14f, 0f, false, false, 208f, 138f)
                close()
                moveTo(62f, 88f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(64f)
                arcTo(2f, 2f, 0f, false, true, 62f, 88f)
                close()
                moveToRelative(32f, 14f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(36f)
                horizontalLineTo(94f)
                close()
                moveToRelative(116f, 66f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(152f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Chair!!
    }

@Suppress("ObjectPropertyName")
private var _Chair: ImageVector? = null
