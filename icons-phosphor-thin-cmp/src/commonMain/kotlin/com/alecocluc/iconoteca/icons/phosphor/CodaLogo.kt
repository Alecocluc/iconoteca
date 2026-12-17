package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CodaLogo: ImageVector
    get() {
        if (_CodaLogo != null) {
            return _CodaLogo!!
        }
        _CodaLogo = ImageVector.Builder(
            name = "CodaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 84f)
                arcToRelative(43.82f, 43.82f, 0f, false, true, 23.69f, 6.73f)
                arcTo(8f, 8f, 0f, false, false, 212f, 84f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(172f)
                arcToRelative(8f, 8f, 0f, false, false, -12.28f, -6.75f)
                curveToRelative(-8f, 5.14f, -14.82f, 7.09f, -23.56f, 6.74f)
                horizontalLineTo(176f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, -88f)
                close()
                moveToRelative(-52f, 44f)
                arcToRelative(52.05f, 52.05f, 0f, false, false, 51.92f, 52f)
                curveToRelative(10.35f, 0.4f, 18.76f, -2f, 28.08f, -8f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(84f)
                arcToRelative(52.24f, 52.24f, 0f, false, false, -80f, 44f)
                close()
            }
        }.build()
        return _CodaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _CodaLogo: ImageVector? = null
