package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FirstAid: ImageVector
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
                moveTo(216f, 90f)
                horizontalLineTo(166f)
                verticalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(104f)
                arcTo(14f, 14f, 0f, false, false, 90f, 40f)
                verticalLineTo(90f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(90f)
                verticalLineToRelative(50f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(166f)
                horizontalLineToRelative(50f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(104f)
                arcTo(14f, 14f, 0f, false, false, 216f, 90f)
                close()
                moveToRelative(2f, 62f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(104f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(104f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _FirstAid!!
    }

@Suppress("ObjectPropertyName")
private var _FirstAid: ImageVector? = null
