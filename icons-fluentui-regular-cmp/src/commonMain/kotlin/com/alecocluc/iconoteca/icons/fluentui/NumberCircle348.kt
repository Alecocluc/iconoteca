package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle348: ImageVector
    get() {
        if (_NumberCircle348 != null) {
            return _NumberCircle348!!
        }
        _NumberCircle348 = ImageVector.Builder(
            name = "NumberCircle348",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 0f, -35f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveToRelative(19.25f, -1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.25f)
                curveToRelative(2.3f, 0f, 4f, 1.7f, 4f, 3.63f)
                curveToRelative(0f, 1.91f, -1.7f, 3.62f, -4f, 3.62f)
                curveToRelative(-1.32f, 0f, -2.4f, -0.49f, -3.16f, -1f)
                arcToRelative(6.43f, 6.43f, 0f, false, true, -1.12f, -0.97f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.94f, 1.57f)
                lineToRelative(0.01f, 0.02f)
                arcToRelative(2.12f, 2.12f, 0f, false, false, 0.12f, 0.14f)
                lineToRelative(0.33f, 0.33f)
                arcTo(8.12f, 8.12f, 0f, false, false, 24.5f, 35f)
                curveToRelative(3.5f, 0.01f, 6.5f, -2.65f, 6.5f, -6.12f)
                arcTo(5.97f, 5.97f, 0f, false, false, 28.43f, 24f)
                arcTo(5.97f, 5.97f, 0f, false, false, 31f, 19.12f)
                curveToRelative(0f, -3.46f, -3f, -6.12f, -6.5f, -6.12f)
                curveToRelative(-1.96f, 0f, -3.51f, 0.73f, -4.56f, 1.43f)
                arcToRelative(8.92f, 8.92f, 0f, false, false, -1.62f, 1.42f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-0.02f, 0.01f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.01f, 0.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.94f, 1.58f)
                lineToRelative(0.26f, -0.28f)
                curveToRelative(0.2f, -0.18f, 0.48f, -0.44f, 0.86f, -0.7f)
                curveToRelative(0.77f, -0.51f, 1.84f, -1f, 3.16f, -1f)
                curveToRelative(2.3f, 0f, 4f, 1.7f, 4f, 3.63f)
                curveToRelative(0f, 1.91f, -1.7f, 3.62f, -4f, 3.62f)
                horizontalLineToRelative(-1.25f)
                close()
                moveToRelative(-4.96f, -6.87f)
                lineToRelative(0.02f, -0.01f)
                lineToRelative(0.01f, -0.02f)
            }
        }.build()
        return _NumberCircle348!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle348: ImageVector? = null
