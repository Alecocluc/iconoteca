package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileVue: ImageVector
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
            ) {
                moveTo(87.3f, 156f)
                lineToRelative(-20f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -22.6f, 0f)
                lineToRelative(-20f, -56f)
                arcTo(12f, 12f, 0f, false, true, 47.3f, 148f)
                lineTo(56f, 172.32f)
                lineTo(64.7f, 148f)
                arcTo(12f, 12f, 0f, false, true, 87.3f, 156f)
                close()
                moveTo(212f, 196f)
                horizontalLineTo(192f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(192f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-68f, -56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(38f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(38f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 144f, 140f)
                close()
                moveTo(36f, 108f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, true, 56f, 20f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 3.52f)
                lineToRelative(56f, 56f)
                arcTo(12f, 12f, 0f, false, true, 220f, 88f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(44f)
                horizontalLineTo(60f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(160f, 80f)
                horizontalLineToRelative(23f)
                lineTo(160f, 57f)
                close()
            }
        }.build()
        return _FileVue!!
    }

@Suppress("ObjectPropertyName")
private var _FileVue: ImageVector? = null
