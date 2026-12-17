package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileVue: ImageVector
    get() {
        if (_FileVue != null) {
            return _FileVue!!
        }
        _FileVue = ImageVector.Builder(
            name = "FileVue",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(87.54f, 154.69f)
                lineToRelative(-20f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -15.07f, 0f)
                lineToRelative(-20f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, -5.38f)
                lineTo(60f, 184.21f)
                lineToRelative(12.47f, -34.9f)
                arcToRelative(8f, 8f, 0f, false, true, 15.07f, 5.38f)
                close()
                moveTo(208f, 160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(184f)
                verticalLineTo(188f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(184f)
                verticalLineTo(160f)
                close()
                moveToRelative(-64f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(38f)
                arcToRelative(10f, 10f, 0f, false, true, -20f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(38f)
                arcToRelative(26f, 26f, 0f, false, false, 52f, 0f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 144f, 144f)
                close()
                moveToRelative(72f, -56f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(40f)
                horizontalLineTo(56f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
                moveToRelative(-27.31f, -8f)
                lineTo(160f, 51.31f)
                verticalLineTo(80f)
                close()
            }
        }.build()
        return _FileVue!!
    }

@Suppress("ObjectPropertyName")
private var _FileVue: ImageVector? = null
