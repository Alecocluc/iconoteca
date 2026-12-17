package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CopySimple: ImageVector
    get() {
        if (_CopySimple != null) {
            return _CopySimple!!
        }
        _CopySimple = ImageVector.Builder(
            name = "CopySimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 68f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, false, 184f, 68f)
                close()
                moveToRelative(-4f, 144f)
                horizontalLineTo(44f)
                verticalLineTo(76f)
                horizontalLineTo(180f)
                close()
                moveTo(220f, 40f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 40f)
                close()
            }
        }.build()
        return _CopySimple!!
    }

@Suppress("ObjectPropertyName")
private var _CopySimple: ImageVector? = null
