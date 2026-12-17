package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FireExtinguisher: ImageVector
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
                moveTo(219.45f, 44.51f)
                lineTo(170.07f, 29.7f)
                lineTo(185f, 22.93f)
                arcTo(12f, 12f, 0f, true, false, 175f, 1.08f)
                lineToRelative(-41.78f, 19f)
                arcTo(84.09f, 84.09f, 0f, false, false, 52f, 104f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(92f)
                verticalLineToRelative(52f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(104f)
                arcToRelative(44.08f, 44.08f, 0f, false, false, -32f, -42.32f)
                verticalLineTo(48.13f)
                lineTo(212.55f, 67.5f)
                arcTo(11.81f, 11.81f, 0f, false, false, 216f, 68f)
                arcToRelative(12f, 12f, 0f, false, false, 3.45f, -23.49f)
                close()
                moveTo(76f, 156f)
                verticalLineTo(104f)
                arcToRelative(60.1f, 60.1f, 0f, false, true, 48f, -58.79f)
                verticalLineTo(61.68f)
                arcTo(44.06f, 44.06f, 0f, false, false, 92f, 104f)
                verticalLineToRelative(52f)
                close()
                moveToRelative(40f, 72f)
                verticalLineTo(180f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(40f, -124f)
                verticalLineToRelative(52f)
                horizontalLineTo(116f)
                verticalLineTo(104f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
            }
        }.build()
        return _FireExtinguisher!!
    }

@Suppress("ObjectPropertyName")
private var _FireExtinguisher: ImageVector? = null
