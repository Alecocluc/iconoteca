package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCardLink20: ImageVector
    get() {
        if (_ContactCardLink20 != null) {
            return _ContactCardLink20!!
        }
        _ContactCardLink20 = ImageVector.Builder(
            name = "ContactCardLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-1.55f, 0.75f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.95f, 0.95f)
                curveToRelative(0f, 0.85f, 0.58f, 1.58f, 1.4f, 1.79f)
                lineToRelative(0.06f, 0.01f)
                curveToRelative(0.68f, 0.18f, 1.4f, 0.18f, 2.08f, 0f)
                lineToRelative(0.06f, -0.01f)
                curveToRelative(0.82f, -0.2f, 1.4f, -0.94f, 1.4f, -1.8f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, -0.95f, -0.94f)
                horizontalLineToRelative(-3.1f)
                close()
                moveTo(11f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(9.04f, 15f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5.29f)
                curveToRelative(0.35f, 0.05f, 0.69f, 0.15f, 1f, 0.3f)
                verticalLineTo(5.75f)
                curveTo(18f, 4.78f, 17.22f, 4f, 16.25f, 4f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 4f, 2f, 4.78f, 2f, 5.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.59f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.3f, -1f)
                close()
                moveToRelative(3.46f, -3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _ContactCardLink20!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCardLink20: ImageVector? = null
