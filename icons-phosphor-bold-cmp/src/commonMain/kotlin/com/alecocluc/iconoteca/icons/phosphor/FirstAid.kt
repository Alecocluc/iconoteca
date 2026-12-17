package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FirstAid: ImageVector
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
                moveTo(216f, 84f)
                horizontalLineTo(172f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(104f)
                arcTo(20f, 20f, 0f, false, false, 84f, 40f)
                verticalLineTo(84f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(84f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(172f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(104f)
                arcTo(20f, 20f, 0f, false, false, 216f, 84f)
                close()
                moveToRelative(-4f, 64f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(52f)
                horizontalLineTo(108f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(44f)
                verticalLineTo(108f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(44f)
                horizontalLineToRelative(40f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(52f)
                close()
            }
        }.build()
        return _FirstAid!!
    }

@Suppress("ObjectPropertyName")
private var _FirstAid: ImageVector? = null
