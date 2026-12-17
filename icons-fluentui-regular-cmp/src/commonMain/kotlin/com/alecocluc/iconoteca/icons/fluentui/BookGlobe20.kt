package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookGlobe20: ImageVector
    get() {
        if (_BookGlobe20 != null) {
            return _BookGlobe20!!
        }
        _BookGlobe20 = ImageVector.Builder(
            name = "BookGlobe20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(15f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                close()
                moveTo(7.04f, 8f)
                horizontalLineToRelative(0.97f)
                curveToRelative(0.05f, -0.77f, 0.2f, -1.49f, 0.42f, -2.06f)
                arcTo(3f, 3f, 0f, false, false, 7.04f, 8f)
                close()
                moveTo(6f, 8.5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(6.96f, -0.5f)
                arcToRelative(3f, 3f, 0f, false, false, -1.4f, -2.06f)
                curveToRelative(0.23f, 0.57f, 0.38f, 1.29f, 0.43f, 2.06f)
                horizontalLineToRelative(0.97f)
                close()
                moveToRelative(-0.97f, 1f)
                curveToRelative(-0.05f, 0.77f, -0.2f, 1.49f, -0.42f, 2.06f)
                arcTo(3f, 3f, 0f, false, false, 12.96f, 9f)
                horizontalLineToRelative(-0.97f)
                close()
                moveToRelative(-1f, -1f)
                arcToRelative(5.56f, 5.56f, 0f, false, false, -0.39f, -1.78f)
                arcToRelative(1.88f, 1.88f, 0f, false, false, -0.37f, -0.59f)
                curveToRelative(-0.11f, -0.11f, -0.2f, -0.13f, -0.23f, -0.13f)
                curveToRelative(-0.04f, 0f, -0.12f, 0.02f, -0.23f, 0.13f)
                curveToRelative(-0.12f, 0.12f, -0.25f, 0.31f, -0.37f, 0.6f)
                curveToRelative(-0.2f, 0.45f, -0.34f, 1.06f, -0.38f, 1.77f)
                horizontalLineToRelative(1.96f)
                close()
                moveTo(9.01f, 9f)
                curveToRelative(0.04f, 0.7f, 0.18f, 1.32f, 0.38f, 1.78f)
                curveToRelative(0.12f, 0.28f, 0.25f, 0.47f, 0.37f, 0.59f)
                curveToRelative(0.11f, 0.11f, 0.2f, 0.13f, 0.23f, 0.13f)
                curveToRelative(0.04f, 0f, 0.12f, -0.02f, 0.23f, -0.13f)
                curveToRelative(0.12f, -0.12f, 0.25f, -0.31f, 0.37f, -0.6f)
                curveToRelative(0.2f, -0.45f, 0.34f, -1.06f, 0.38f, -1.77f)
                horizontalLineTo(9.02f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineToRelative(-0.98f)
                arcToRelative(3f, 3f, 0f, false, false, 1.4f, 2.06f)
                arcTo(6.75f, 6.75f, 0f, false, true, 8f, 9f)
                close()
            }
        }.build()
        return _BookGlobe20!!
    }

@Suppress("ObjectPropertyName")
private var _BookGlobe20: ImageVector? = null
