package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowFingerprint16: ImageVector
    get() {
        if (_WindowFingerprint16 != null) {
            return _WindowFingerprint16!!
        }
        _WindowFingerprint16 = ImageVector.Builder(
            name = "WindowFingerprint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.18f, 0.03f, 0.34f, 0.09f, 0.5f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                close()
                moveToRelative(7.7f, 3.09f)
                curveToRelative(-0.33f, 0.08f, -0.7f, -0.15f, -0.7f, -0.5f)
                curveToRelative(0f, -0.2f, 0.13f, -0.38f, 0.32f, -0.43f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.12f, 2.16f)
                curveToRelative(0.17f, 0.32f, -0.08f, 0.68f, -0.44f, 0.68f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, -0.5f, -0.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.8f, -1.61f)
                close()
                moveToRelative(-2.5f, 0.36f)
                curveToRelative(0.3f, -0.34f, 0.8f, -0.08f, 0.8f, 0.37f)
                curveToRelative(0f, 0.15f, -0.06f, 0.29f, -0.16f, 0.4f)
                curveToRelative(-0.52f, 0.61f, -0.84f, 1.4f, -0.84f, 2.28f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.18f, 0.45f, -2.25f, 1.2f, -3.05f)
                close()
                moveTo(15.53f, 11f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, 0.47f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.27f, 0.2f, -0.5f, 0.47f, -0.5f)
                horizontalLineToRelative(0.06f)
                close()
                moveToRelative(-5.53f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(1.5f, -2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _WindowFingerprint16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowFingerprint16: ImageVector? = null
