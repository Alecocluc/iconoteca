package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AlignLeft: ImageVector
    get() {
        if (_AlignLeft != null) {
            return _AlignLeft!!
        }
        _AlignLeft = ImageVector.Builder(
            name = "AlignLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 40f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(24f, 64f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 80f, 52f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 68f, 104f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
                moveToRelative(152f, 48f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 152f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _AlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft: ImageVector? = null
