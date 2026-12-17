package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonEdit32: ImageVector
    get() {
        if (_PersonEdit32 != null) {
            return _PersonEdit32!!
        }
        _PersonEdit32 = ImageVector.Builder(
            name = "PersonEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.07f, 16.85f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.68f, -1.21f)
                lineToRelative(8.57f, -8.64f)
                close()
                moveTo(20.84f, 20f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.95f, 2.76f, 4.1f)
                curveToRelative(1.58f, 1.01f, 3.74f, 1.7f, 6.19f, 1.87f)
                lineToRelative(-0.37f, 1.4f)
                curveToRelative(-0.05f, 0.2f, -0.07f, 0.38f, -0.08f, 0.57f)
                arcToRelative(15.1f, 15.1f, 0f, false, true, -6.82f, -2.15f)
                curveTo(5.52f, 26.42f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(15.32f)
                lineToRelative(-1.98f, 2f)
                close()
                moveTo(16f, 2f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
        }.build()
        return _PersonEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonEdit32: ImageVector? = null
