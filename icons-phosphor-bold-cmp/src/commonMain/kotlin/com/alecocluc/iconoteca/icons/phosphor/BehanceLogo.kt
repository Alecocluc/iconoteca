package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BehanceLogo: ImageVector
    get() {
        if (_BehanceLogo != null) {
            return _BehanceLogo!!
        }
        _BehanceLogo = ImageVector.Builder(
            name = "BehanceLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117.82f, 121.39f)
                arcTo(42f, 42f, 0f, false, false, 86f, 52f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(90f)
                arcToRelative(46f, 46f, 0f, false, false, 27.82f, -82.61f)
                close()
                moveTo(44f, 76f)
                horizontalLineTo(86f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 36f)
                horizontalLineTo(44f)
                close()
                moveTo(90f, 180f)
                horizontalLineTo(44f)
                verticalLineTo(136f)
                horizontalLineTo(90f)
                arcToRelative(22f, 22f, 0f, false, true, 0f, 44f)
                close()
                moveTo(156f, 76f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(168f)
                arcTo(12f, 12f, 0f, false, true, 156f, 76f)
                close()
                moveToRelative(44f, 24f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                arcToRelative(51.45f, 51.45f, 0f, false, false, 22.7f, -5.21f)
                arcToRelative(12f, 12f, 0f, true, false, -10.49f, -21.58f)
                arcTo(27.73f, 27.73f, 0f, false, true, 200f, 180f)
                arcToRelative(28.05f, 28.05f, 0f, false, true, -25.3f, -16f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(52.06f, 52.06f, 0f, false, false, 200f, 100f)
                close()
                moveToRelative(-25.3f, 40f)
                arcToRelative(28f, 28f, 0f, false, true, 50.6f, 0f)
                close()
            }
        }.build()
        return _BehanceLogo!!
    }

@Suppress("ObjectPropertyName")
private var _BehanceLogo: ImageVector? = null
