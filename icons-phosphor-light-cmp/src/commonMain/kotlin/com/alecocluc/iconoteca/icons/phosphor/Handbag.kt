package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Handbag: ImageVector
    get() {
        if (_Handbag != null) {
            return _Handbag!!
        }
        _Handbag = ImageVector.Builder(
            name = "Handbag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.9f, 198.36f)
                lineToRelative(-14.25f, -120f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, -14f, -12.36f)
                horizontalLineTo(174f)
                verticalLineTo(64f)
                arcToRelative(46f, 46f, 0f, false, false, -92f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(46.33f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, -14f, 12.36f)
                lineToRelative(-14.25f, 120f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 15.64f)
                horizontalLineTo(223.92f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -15.64f)
                close()
                moveTo(94f, 64f)
                arcToRelative(34f, 34f, 0f, false, true, 68f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(94f)
                close()
                moveTo(225.5f, 201.3f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, -1.58f, 0.7f)
                horizontalLineTo(32.08f)
                arcToRelative(2.07f, 2.07f, 0f, false, true, -1.58f, -0.7f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -0.49f, -1.53f)
                lineToRelative(14.26f, -120f)
                arcTo(2f, 2f, 0f, false, true, 46.33f, 78f)
                horizontalLineTo(82f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(78f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(78f)
                horizontalLineToRelative(35.67f)
                arcToRelative(2f, 2f, 0f, false, true, 2.06f, 1.77f)
                lineToRelative(14.26f, 120f)
                arcTo(1.92f, 1.92f, 0f, false, true, 225.5f, 201.3f)
                close()
            }
        }.build()
        return _Handbag!!
    }

@Suppress("ObjectPropertyName")
private var _Handbag: ImageVector? = null
