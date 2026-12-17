package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GitMerge: ImageVector
    get() {
        if (_GitMerge != null) {
            return _GitMerge!!
        }
        _GitMerge = ImageVector.Builder(
            name = "GitMerge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 114f)
                arcToRelative(30.05f, 30.05f, 0f, false, false, -29.4f, 24f)
                horizontalLineTo(152f)
                arcToRelative(42.2f, 42.2f, 0f, false, true, -33.6f, -16.8f)
                lineTo(90.56f, 84.08f)
                arcTo(30f, 30f, 0f, true, false, 74f, 85.4f)
                verticalLineToRelative(85.2f)
                arcToRelative(30f, 30f, 0f, true, false, 12f, 0f)
                verticalLineTo(98f)
                lineToRelative(22.8f, 30.4f)
                arcTo(54.26f, 54.26f, 0f, false, false, 152f, 150f)
                horizontalLineToRelative(26.6f)
                arcTo(30f, 30f, 0f, true, false, 208f, 114f)
                close()
                moveTo(62f, 56f)
                arcTo(18f, 18f, 0f, true, true, 80f, 74f)
                arcTo(18f, 18f, 0f, false, true, 62f, 56f)
                close()
                moveTo(98f, 200f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 98f, 200f)
                close()
                moveToRelative(110f, -38f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 208f, 162f)
                close()
            }
        }.build()
        return _GitMerge!!
    }

@Suppress("ObjectPropertyName")
private var _GitMerge: ImageVector? = null
