package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FireExtinguisher: ImageVector
    get() {
        if (_FireExtinguisher != null) {
            return _FireExtinguisher!!
        }
        _FireExtinguisher = ImageVector.Builder(
            name = "FireExtinguisher",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(217.72f, 50.25f)
                lineTo(152.21f, 30.6f)
                lineToRelative(34.47f, -17.23f)
                arcToRelative(6f, 6f, 0f, true, false, -5.36f, -10.74f)
                lineTo(134.51f, 26f)
                arcTo(78.07f, 78.07f, 0f, false, false, 58f, 104f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(174f)
                horizontalLineTo(90f)
                verticalLineToRelative(58f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(104f)
                arcToRelative(46.07f, 46.07f, 0f, false, false, -40f, -45.6f)
                verticalLineTo(40.07f)
                lineToRelative(72.27f, 21.68f)
                arcTo(6.14f, 6.14f, 0f, false, false, 216f, 62f)
                arcToRelative(6f, 6f, 0f, false, false, 1.72f, -11.75f)
                close()
                moveTo(70f, 162f)
                verticalLineTo(104f)
                arcToRelative(66.07f, 66.07f, 0f, false, true, 60f, -65.71f)
                verticalLineTo(58.4f)
                arcTo(46.07f, 46.07f, 0f, false, false, 90f, 104f)
                verticalLineToRelative(58f)
                close()
                moveToRelative(98f, 72f)
                horizontalLineTo(104f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(174f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(58f)
                arcTo(2f, 2f, 0f, false, true, 168f, 234f)
                close()
                moveToRelative(2f, -130f)
                verticalLineToRelative(58f)
                horizontalLineTo(102f)
                verticalLineTo(104f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
