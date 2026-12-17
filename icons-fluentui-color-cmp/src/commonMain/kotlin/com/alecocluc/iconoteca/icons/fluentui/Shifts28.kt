package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Shifts28: ImageVector
    get() {
        if (_Shifts28 != null) {
            return _Shifts28!!
        }
        _Shifts28 = ImageVector.Builder(
            name = "Shifts28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(15.5f)
                curveTo(3f, 23.55f, 4.46f, 25f, 6.25f, 25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(25f, 4.45f, 23.54f, 3f, 21.75f, 3f)
                horizontalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF1EC8B0), 1f to Color(0xFF2764E7), start = Offset(6.67f, 1.78f), end = Offset(17.67f, 26.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(15.5f)
                curveTo(3f, 23.55f, 4.46f, 25f, 6.25f, 25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(25f, 4.45f, 23.54f, 3f, 21.75f, 3f)
                horizontalLineTo(6.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFFD9D9D9)),
            ) {
                moveTo(14.5f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.5f)
                verticalLineTo(7.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFDEDEFF), start = Offset(12.89f, 7.64f), end = Offset(10.44f, 16.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(14.5f)
                verticalLineTo(7.75f)
                close()
            }
        }.build()
        return _Shifts28!!
    }

@Suppress("ObjectPropertyName")
private var _Shifts28: ImageVector? = null
