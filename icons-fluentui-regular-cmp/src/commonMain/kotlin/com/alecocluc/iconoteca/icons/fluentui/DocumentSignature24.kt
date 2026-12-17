package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSignature24: ImageVector
    get() {
        if (_DocumentSignature24 != null) {
            return _DocumentSignature24!!
        }
        _DocumentSignature24 = ImageVector.Builder(
            name = "DocumentSignature24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.17f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                lineToRelative(5.1f, 5.1f)
                lineToRelative(-0.3f, 0.27f)
                lineTo(16.36f, 10f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2.85f)
                lineToRelative(1.5f, -1.5f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
                moveToRelative(10f, 4.5f)
                horizontalLineToRelative(3.38f)
                lineTo(13.5f, 4.62f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(-0.8f, 6.07f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, true, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.34f, 0.35f, -0.78f, 0.6f, -1.25f, 0.71f)
                lineToRelative(-1.83f, 0.46f)
                arcTo(1.1f, 1.1f, 0f, false, true, 13f, 19f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.32f)
                lineToRelative(0.42f, -1.68f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                close()
            }
        }.build()
        return _DocumentSignature24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature24: ImageVector? = null
