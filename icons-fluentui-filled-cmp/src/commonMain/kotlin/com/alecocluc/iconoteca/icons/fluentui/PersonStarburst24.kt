package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStarburst24: ImageVector
    get() {
        if (_PersonStarburst24 != null) {
            return _PersonStarburst24!!
        }
        _PersonStarburst24 = ImageVector.Builder(
            name = "PersonStarburst24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.84f, 2.03f)
                lineToRelative(0.33f, 0.14f)
                lineToRelative(1.28f, 0.63f)
                curveToRelative(0.35f, 0.17f, 0.76f, 0.17f, 1.1f, 0f)
                lineToRelative(1.29f, -0.63f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.68f, 1.25f)
                lineToRelative(0.07f, 0.17f)
                lineToRelative(0.07f, 0.16f)
                lineToRelative(0.46f, 1.36f)
                curveToRelative(0.12f, 0.36f, 0.41f, 0.65f, 0.78f, 0.78f)
                lineToRelative(1.35f, 0.46f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.58f, 3.81f)
                lineToRelative(-0.63f, 1.29f)
                curveToRelative(-0.17f, 0.35f, -0.17f, 0.75f, 0f, 1.1f)
                lineToRelative(0.63f, 1.28f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -1.58f, 3.82f)
                lineToRelative(-1.35f, 0.46f)
                curveToRelative(-0.37f, 0.13f, -0.66f, 0.42f, -0.78f, 0.78f)
                lineToRelative(-0.46f, 1.36f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.82f, 1.58f)
                lineToRelative(-1.28f, -0.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.1f, 0f)
                lineToRelative(-1.3f, 0.63f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.8f, -1.58f)
                lineToRelative(-0.47f, -1.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.78f, -0.78f)
                lineToRelative(-1.35f, -0.46f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -1.59f, -3.82f)
                lineToRelative(0.64f, -1.28f)
                curveToRelative(0.17f, -0.35f, 0.17f, -0.75f, 0f, -1.1f)
                lineToRelative(-0.64f, -1.29f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.59f, -3.81f)
                lineToRelative(1.35f, -0.46f)
                curveToRelative(0.37f, -0.13f, 0.66f, -0.42f, 0.78f, -0.78f)
                lineToRelative(0.46f, -1.36f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.49f, -1.72f)
                close()
                moveTo(15.02f, 12f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.24f, 0.74f, 2.51f, 2.07f, 3.28f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 2.93f, 0.75f)
                arcToRelative(5.6f, 5.6f, 0f, false, false, 2.92f, -0.75f)
                arcTo(3.87f, 3.87f, 0f, false, false, 17f, 14f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(15.02f)
                close()
                moveTo(12f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, -5.5f)
                close()
            }
        }.build()
        return _PersonStarburst24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStarburst24: ImageVector? = null
