package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitMerge: ImageVector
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
                moveTo(208f, 116f)
                arcToRelative(28f, 28f, 0f, false, false, -27.71f, 24f)
                horizontalLineTo(152f)
                arcToRelative(44.2f, 44.2f, 0f, false, true, -35.2f, -17.6f)
                lineTo(87.28f, 83f)
                arcTo(28f, 28f, 0f, true, false, 76f, 83.71f)
                verticalLineToRelative(88.58f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                verticalLineTo(92f)
                lineToRelative(26.4f, 35.2f)
                arcTo(52.26f, 52.26f, 0f, false, false, 152f, 148f)
                horizontalLineToRelative(28.29f)
                arcTo(28f, 28f, 0f, true, false, 208f, 116f)
                close()
                moveTo(60f, 56f)
                arcTo(20f, 20f, 0f, true, true, 80f, 76f)
                arcTo(20f, 20f, 0f, false, true, 60f, 56f)
                close()
                moveToRelative(40f, 144f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 100f, 200f)
                close()
                moveToRelative(108f, -36f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 208f, 164f)
                close()
            }
        }.build()
        return _GitMerge!!
    }

@Suppress("ObjectPropertyName")
private var _GitMerge: ImageVector? = null
