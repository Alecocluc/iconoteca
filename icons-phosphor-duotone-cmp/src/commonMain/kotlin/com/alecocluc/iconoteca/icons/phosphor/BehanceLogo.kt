package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BehanceLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 152f)
                horizontalLineTo(160f)
                arcToRelative(40f, 40f, 0f, false, true, 80f, 0f)
                close()
                moveTo(94f, 124f)
                horizontalLineTo(90f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, -60f)
                horizontalLineTo(32f)
                verticalLineTo(192f)
                horizontalLineTo(94f)
                arcToRelative(34f, 34f, 0f, false, false, 0f, -68f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(168f)
                arcTo(8f, 8f, 0f, false, true, 160f, 80f)
                close()
                moveToRelative(-24f, 78f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, 42f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(90f)
                arcToRelative(38f, 38f, 0f, false, true, 25.65f, 66f)
                arcTo(42f, 42f, 0f, false, true, 136f, 158f)
                close()
                moveTo(40f, 116f)
                horizontalLineTo(90f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, -44f)
                horizontalLineTo(40f)
                close()
                moveToRelative(80f, 42f)
                arcToRelative(26f, 26f, 0f, false, false, -26f, -26f)
                horizontalLineTo(40f)
                verticalLineToRelative(52f)
                horizontalLineTo(94f)
                arcTo(26f, 26f, 0f, false, false, 120f, 158f)
                close()
                moveToRelative(128f, -6f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(169f)
                arcToRelative(32f, 32f, 0f, false, false, 56.59f, 11.2f)
                arcToRelative(8f, 8f, 0f, false, true, 12.8f, 9.61f)
                arcTo(48f, 48f, 0f, true, true, 248f, 152f)
                close()
                moveToRelative(-17f, -8f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                close()
            }
        }.build()
        return _BehanceLogo!!
    }

@Suppress("ObjectPropertyName")
private var _BehanceLogo: ImageVector? = null
