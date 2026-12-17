package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Barbell: ImageVector
    get() {
        if (_Barbell != null) {
            return _Barbell!!
        }
        _Barbell = ImageVector.Builder(
            name = "Barbell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(96f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, true, 96f, 64f)
                close()
                moveToRelative(96f, -8f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 192f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 120f)
                horizontalLineToRelative(-8f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(208f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(56f)
                horizontalLineTo(104f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 88f, 48f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 64f)
                verticalLineToRelative(8f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 88f)
                verticalLineToRelative(32f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(48f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(32f, 168f)
                verticalLineTo(88f)
                horizontalLineTo(48f)
                verticalLineToRelative(80f)
                close()
                moveToRelative(56f, 24f)
                horizontalLineTo(64f)
                verticalLineTo(64f)
                horizontalLineTo(88f)
                verticalLineTo(192f)
                close()
                moveToRelative(104f, 0f)
                horizontalLineTo(168f)
                verticalLineTo(64f)
                horizontalLineToRelative(24f)
                verticalLineTo(175.83f)
                curveToRelative(0f, 0.06f, 0f, 0.11f, 0f, 0.17f)
                reflectiveCurveToRelative(0f, 0.12f, 0f, 0.17f)
                verticalLineTo(192f)
                close()
                moveToRelative(32f, -24f)
                horizontalLineTo(208f)
                verticalLineTo(88f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _Barbell!!
    }

@Suppress("ObjectPropertyName")
private var _Barbell: ImageVector? = null
