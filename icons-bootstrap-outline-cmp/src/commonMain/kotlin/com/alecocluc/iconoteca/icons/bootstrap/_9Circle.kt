package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline._9Circle: ImageVector
    get() {
        if (__9Circle != null) {
            return __9Circle!!
        }
        __9Circle = ImageVector.Builder(
            name = "_9Circle",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, false, 14f, 0f)
                arcTo(7f, 7f, 0f, false, false, 1f, 8f)
                moveToRelative(15f, 0f)
                arcTo(8f, 8f, 0f, true, true, 0f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                moveToRelative(-8.223f, 4.146f)
                curveToRelative(-1.593f, 0f, -2.425f, -0.89f, -2.52f, -1.798f)
                horizontalLineToRelative(1.296f)
                curveToRelative(0.1f, 0.357f, 0.539f, 0.72f, 1.248f, 0.72f)
                curveToRelative(1.36f, 0f, 1.88f, -1.353f, 1.834f, -3.023f)
                horizontalLineToRelative(-0.076f)
                curveToRelative(-0.235f, 0.627f, -0.873f, 1.184f, -1.934f, 1.184f)
                curveToRelative(-1.395f, 0f, -2.566f, -0.961f, -2.566f, -2.666f)
                curveToRelative(0f, -1.711f, 1.242f, -2.731f, 2.87f, -2.731f)
                curveToRelative(1.512f, 0f, 2.971f, 0.867f, 2.971f, 4.014f)
                curveToRelative(0f, 2.836f, -1.02f, 4.3f, -3.123f, 4.3f)
                moveToRelative(0.118f, -3.972f)
                curveToRelative(0.808f, 0f, 1.535f, -0.528f, 1.535f, -1.594f)
                reflectiveCurveToRelative(-0.668f, -1.676f, -1.56f, -1.676f)
                curveToRelative(-0.838f, 0f, -1.517f, 0.616f, -1.517f, 1.659f)
                curveToRelative(0f, 1.072f, 0.708f, 1.61f, 1.54f, 1.61f)
                close()
            }
        }.build()
        return __9Circle!!
    }

@Suppress("ObjectPropertyName")
private var __9Circle: ImageVector? = null
