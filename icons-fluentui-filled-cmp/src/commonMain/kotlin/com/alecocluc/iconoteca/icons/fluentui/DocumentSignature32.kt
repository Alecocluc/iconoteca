package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSignature32: ImageVector
    get() {
        if (_DocumentSignature32 != null) {
            return _DocumentSignature32!!
        }
        _DocumentSignature32 = ImageVector.Builder(
            name = "DocumentSignature32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9f)
                verticalLineTo(2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-7.32f)
                lineToRelative(-5.9f, 5.85f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, -1.96f, 1.11f)
                lineToRelative(-3.02f, 0.78f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13.21f, 26f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(4.17f)
                lineToRelative(0.7f, -2.68f)
                curveToRelative(0.18f, -0.71f, 0.55f, -1.36f, 1.07f, -1.89f)
                lineTo(22.32f, 12f)
                horizontalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
                moveToRelative(9.69f, 0.5f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, -2.1f, 0.5f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2.12f)
                arcToRelative(3f, 3f, 0f, false, true, 1.3f, 0.76f)
                lineToRelative(5.82f, 5.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0.57f, 0.79f)
                close()
                moveToRelative(1.96f, 6.42f)
                lineToRelative(-8.61f, 8.55f)
                curveToRelative(-0.35f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.8f, -3.05f)
                curveToRelative(0.11f, -0.46f, 0.35f, -0.88f, 0.68f, -1.21f)
                lineToRelative(8.57f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _DocumentSignature32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature32: ImageVector? = null
