package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CheckmarkStarburst24: ImageVector
    get() {
        if (_CheckmarkStarburst24 != null) {
            return _CheckmarkStarburst24!!
        }
        _CheckmarkStarburst24 = ImageVector.Builder(
            name = "CheckmarkStarburst24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.35f, 3.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.81f, -1.58f)
                lineToRelative(1.29f, 0.63f)
                curveToRelative(0.35f, 0.17f, 0.75f, 0.17f, 1.1f, 0f)
                lineToRelative(1.28f, -0.63f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.69f, 1.25f)
                lineToRelative(0.07f, 0.16f)
                lineToRelative(0.06f, 0.17f)
                lineToRelative(0.46f, 1.36f)
                curveToRelative(0.13f, 0.36f, 0.42f, 0.65f, 0.78f, 0.78f)
                lineToRelative(1.36f, 0.46f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.58f, 3.81f)
                lineToRelative(-0.63f, 1.29f)
                curveToRelative(-0.17f, 0.35f, -0.17f, 0.75f, 0f, 1.1f)
                lineToRelative(0.63f, 1.29f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -1.58f, 3.81f)
                lineToRelative(-1.36f, 0.46f)
                curveToRelative(-0.36f, 0.13f, -0.65f, 0.42f, -0.78f, 0.78f)
                lineToRelative(-0.46f, 1.36f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.82f, 1.58f)
                lineToRelative(-1.28f, -0.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.1f, 0f)
                lineToRelative(-1.29f, 0.63f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.81f, -1.58f)
                lineToRelative(-0.46f, -1.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.78f, -0.78f)
                lineToRelative(-1.36f, -0.46f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -1.58f, -3.81f)
                lineToRelative(0.63f, -1.29f)
                curveToRelative(0.17f, -0.35f, 0.17f, -0.75f, 0f, -1.1f)
                lineToRelative(-0.63f, -1.29f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.58f, -3.81f)
                lineToRelative(1.36f, -0.46f)
                curveToRelative(0.36f, -0.13f, 0.65f, -0.42f, 0.78f, -0.78f)
                lineToRelative(0.46f, -1.36f)
                close()
                moveToRelative(9.93f, 5.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.47f, 4.47f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5f, -5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _CheckmarkStarburst24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkStarburst24: ImageVector? = null
