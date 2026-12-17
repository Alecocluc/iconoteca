package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FirstAid: ImageVector
    get() {
        if (_FirstAid != null) {
            return _FirstAid!!
        }
        _FirstAid = ImageVector.Builder(
            name = "FirstAid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 92f)
                horizontalLineTo(164f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 92f, 40f)
                verticalLineTo(92f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(92f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(164f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 216f, 92f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _FirstAid!!
    }

@Suppress("ObjectPropertyName")
private var _FirstAid: ImageVector? = null
