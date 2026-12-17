package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonTag20: ImageVector
    get() {
        if (_PersonTag20 != null) {
            return _PersonTag20!!
        }
        _PersonTag20 = ImageVector.Builder(
            name = "PersonTag20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 6.65f, 3f)
                horizontalLineToRelative(-0.14f)
                curveToRelative(-0.8f, 0f, -1.52f, 0.38f, -1.98f, 0.96f)
                arcTo(4f, 4f, 0f, false, true, 5f, 6f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(0.05f, 8f)
                horizontalLineTo(4.01f)
                arcTo(2f, 2f, 0f, false, false, 2f, 13f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.14f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.8f, 0f, 1.58f, -0.07f, 2.31f, -0.22f)
                lineToRelative(-0.85f, -0.87f)
                curveToRelative(-0.47f, 0.06f, -0.95f, 0.09f, -1.46f, 0.09f)
                arcToRelative(8.16f, 8.16f, 0f, false, true, -4.33f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, true, 3f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.48f)
                curveToRelative(0f, -0.18f, 0.02f, -0.35f, 0.05f, -0.52f)
                close()
                moveToRelative(0.95f, 3.4f)
                curveToRelative(0f, 0.39f, 0.15f, 0.77f, 0.43f, 1.05f)
                lineToRelative(3.04f, 3.1f)
                curveToRelative(0.58f, 0.59f, 1.52f, 0.6f, 2.12f, 0.03f)
                lineToRelative(2.95f, -2.84f)
                curveToRelative(0.6f, -0.58f, 0.62f, -1.55f, 0.02f, -2.15f)
                lineToRelative(-3.1f, -3.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.08f, -0.45f)
                horizontalLineToRelative(-2.87f)
                curveToRelative(-0.83f, 0f, -1.51f, 0.68f, -1.51f, 1.51f)
                verticalLineToRelative(2.88f)
                close()
                moveToRelative(2.75f, -0.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _PersonTag20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTag20: ImageVector? = null
